Code for the [Creating Web Applications with Http Servlets](http://kotlinlang.org/docs/tutorials/httpservlets.html) tutorial.

操作系统:ubuntu16.04
先安装gradle:

```
$ sudo apt install gradle

```

生成gradle wrapper：

```
$ gradle wrapper

```

编译：./gradlew clean build
将生成的 war 包（build/libs/servlet-web-applications.war）部署到支持 Jakarta Servlet 6.1 的容器（如 Tomcat 11+）。
访问:http://localhost:8080/servlet-web-applications/hello
