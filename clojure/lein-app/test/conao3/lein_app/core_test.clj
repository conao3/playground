(ns conao3.lein-app.core-test
  (:require [clojure.test :refer :all]
            [conao3.lein-app.core :refer :all]))

(deftest main-test
  (testing "-main prints a greeting"
    (is (= "Hello, World!\n" (with-out-str (-main))))))
