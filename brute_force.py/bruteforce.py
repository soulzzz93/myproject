import itertools
import string
import time

target = "abc"
start = time.time()
found = False

for i in range(1, 9):
    for guess in itertools.product(string.ascii_lowercase, repeat=i):
        attempt = ''.join(guess)
        if attempt == target:
            print(f"Password found: {attempt} in {time.time() - start:.2f} seconds")
            found = True
            break
    if found:
        break




