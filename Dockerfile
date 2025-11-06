FROM tomcat:9.0-jdk17

RUN rm -rf /usr/local/tomcat/conf/server.xml

ENV JAVA_OPTS="-Dfile.encoding=UTF-8 -Dsun.jnu.encoding=UTF-8"

COPY docker/tomcat/conf/server.xml /usr/local/tomcat/conf/server.xml

COPY target/chatbotapp-1.0.war /usr/local/tomcat/webapps/

EXPOSE 8080
CMD ["catalina.sh", "run"]