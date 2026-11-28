(ns conao3.dali.core-test
  (:require [clojure.java.io :as jio]
            [clojure.test :refer :all]
            [conao3.dali.core :refer :all]))

(deftest document-test
  (testing "document is a dali page with one circle"
    (is (= :dali/page (first document)))
    (is (= [:circle
            {:stroke :indigo :stroke-width 4 :fill :darkorange}
            [30 30] 20]
           (second document)))))

(deftest html-test
  (testing "html sets the HTML content type"
    (is (= "text/html; charset=utf-8"
           (get-in (html {:status 200 :headers {} :body "x"})
                   [:headers "Content-Type"])))))

(deftest handler-test
  (testing "unknown path returns 404"
    (let [res (handler {:request-method :get :uri "/nope"})]
      (is (= 404 (:status res)))
      (is (= "<h1>404 page not found</h1>" (:body res)))))
  (testing "resources are served under /png"
    (let [res (handler {:request-method :get :uri "/png/hello.png"})]
      (is (= 200 (:status res)))
      (is (some? (:body res))))))

(deftest render-png-test
  (testing "render-png writes a PNG file"
    (let [file (java.io.File/createTempFile "dali-test" ".png")
          path (.getPath file)]
      (try
        (render-png path)
        (let [bytes (with-open [in (jio/input-stream file)]
                      (let [buf (byte-array 8)]
                        (.read in buf)
                        (vec buf)))]
          (is (pos? (.length file)))
          (is (= [-119 80 78 71 13 10 26 10] bytes)))
        (finally
          (.delete file))))))
