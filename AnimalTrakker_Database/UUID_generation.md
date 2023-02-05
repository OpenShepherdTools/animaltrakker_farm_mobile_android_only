---
publish: false
---
# SQLite UUID extension
https://sqlite.org/src/file/ext/misc/uuid.c

or even better use this repository where it and several other useful extensions are already compiled for Macs
https://github.com/nalgeon/sqlean

## Trying to load extensions in SQLite
https://www.cafe-encounter.net/p3244/installing-and-using-sqlite-extensions-on-macos-and-maybe-windows-linux-too

## How to get past the not authorized but it didn't work
https://til.simonwillison.net/sqlite/trying-macos-extensions

# Python
```python
>>> import uuid

>>> # make a random UUID
>>> uuid.uuid4()
UUID('bd65600d-8669-4903-8a14-af88203add38')

>>> # Convert a UUID to a string of hex digits in standard form
>>> str(uuid.uuid4())
'f50ec0b7-f960-400d-91f0-c42a6d44e3d0'

>>> # Convert a UUID to a 32-character hexadecimal string
>>> uuid.uuid4().hex
'9fe2c4e93f654fdbb24c02b15259716c'
```

# Android
## Working version
This will generate a type 4 UUID

```JAVA
import java.util.UUID;

// Then in the code do the following

String my_uuid;

my_UUID = UUID.randomUUID().toString();

```

## Not Working Version
Note: This didn't work for me at all
https://stackoverflow.com/questions/11888055/include-uuid-h-into-android-ndk-project

The command indeed works in Android, although your program will have to read this (`/proc/sys/kernel/random/uuid`) file rather than call the library.

So if you take `String getStringFromFile(String filePath)` [here](https://stackoverflow.com/a/13357785/755804),

```c
getStringFromFile("/proc/sys/kernel/random/uuid")
```

will return an uuid that you can, for example, print to the log:

```c
D/~~~     ( 5065): uuid=418ebd25-4f6e-4431-b31e-784703ea6093
```

# More UUID info in Android
https://stackoverflow.com/questions/59572749/using-uuid-for-primary-key-using-room-with-android
