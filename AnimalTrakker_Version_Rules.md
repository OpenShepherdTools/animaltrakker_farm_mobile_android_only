---
publish: false
---

# Versioning General Info
We plan to follow the semantic versioning rules in general but also adding a date stamp for the python apps.

Trying to basically follow the rules here;
https://www.python.org/dev/peps/pep-0440/

Consider using one of these tools
https://docs.openstack.org/pbr/latest/

https://jacobtomlinson.dev/posts/2020/versioning-and-formatting-your-python-code/

https://py-pkgs.org/07-releasing-versioning.html

# Java Code Versions
In Java the version numbers are in the AndroidManifest.xml file.

So Bull Test and Farm Mobile will have their versions defined using the 
android:versionName="0.1.3" option in the top of the Manifest file as shown in the example below. 

```
<?xml version="1.0" encoding="utf-8"?>  
<manifest xmlns:android="http://schemas.android.com/apk/res/android"  
 package="com.weyr_associates.animaltrakkermobile"  
 android:versionCode="4"  
 android:versionName="0.1.3" >
 ```

Release candidates are designated with an RC then a number at the end of the version in the Manifest file.
```
<?xml version="1.0" encoding="utf-8"?>  
<manifest xmlns:android="http://schemas.android.com/apk/res/android"  
 package="com.weyr_associates.animaltrakkermobile"  
 android:versionCode="4"  
 android:versionName="0.1.3RC11" >
 ```
 
# Python Code Versions
Version numbers formatted as follows

\<integer major version\>.\<integer minor version\>.\<integer patch point\>.\<release date in yyyy-mm-dd format\>

so a typical release number will look like this

0.0.2.2022-02-26

In Python the version will be in the top level .py file. The standard is the same and complies with the PEP standards for python release. 

# Comments and Notes
I need to figure out how to incorporate the GIT changes into the python versions. 

Also how to use the __version__ construct in Python

We could go with a Git based approach but we have to clean up how we do commits and pulls first.