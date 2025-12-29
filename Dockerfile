FROM quay.io/wildfly/wildfly:26.1.3.Final-jdk11

# Copier le WAR dans le dossier de déploiement WildFly
COPY target/internship-management.war /opt/jboss/wildfly/standalone/deployments/

# Exposer le port 8080
EXPOSE 8080

# Démarrer WildFly
CMD ["/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0"]
