import html
import re
import urllib.request


def main() -> None:
    url = input("URL: ")
    body = urllib.request.urlopen(url).read().decode()
    cells = [
        html.unescape(re.sub(r"<[^>]+>", "", td)).strip()
        for td in re.findall(r"<td[^>]*>.*?</td>", body, re.DOTALL)
    ]
    grid = {
        (int(x), int(y)): c for x, c, y in zip(cells[3::3], cells[4::3], cells[5::3])
    }

    d = {}
    x_max, y_max = -1, -1
    for (x, y), char in grid.items():
        x_max = max(x_max, x)
        y_max = max(y_max, y)
        if not d.get(x):
            d[x] = {y: char}
        else:
            d[x][y] = char

    for y in range(y_max, 0, -1):
        for x in range(x_max):
            print(d.get(x, {}).get(y, " "), end="")
        print()


if __name__ == "__main__":
    main()
