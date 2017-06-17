Code for the [Creating Web Applications with Http Servlets](http://kotlinlang.org/docs/tutorials/httpservlets.html) tutorial.

操作系统:ubuntu16.04
先安装grade:

```
$ sudo apt install gradle

```

生成gradle wrapper：

```
$ gradle wrapper

```

编译：  ./gradlew clean build
将生成的war包复制到/var/lib/tomcat8/webapps/
访问:http://localhost:8080/servlet-web-applications/hello
