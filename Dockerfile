FROM tomcat:9-jdk11
RUN rm -rf /usr/local/tomcat/webapps/ROOT
COPY target/scenic-ticket.war /usr/local/tomcat/webapps/scenic.war
ENV JAVA_OPTS="-Dfile.encoding=UTF-8"
EXPOSE 8080
