FROM tomcat:9.0.125-jdk17-temurin AS build
WORKDIR /build
COPY . .
RUN sh build-war.sh "$CATALINA_HOME/lib/servlet-api.jar" /tmp/WiserWeb.war

FROM tomcat:9.0.125-jre17-temurin
COPY --from=build /tmp/WiserWeb.war /usr/local/tomcat/webapps/WiserWeb.war
