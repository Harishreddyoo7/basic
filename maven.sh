#!/bin/bash

# Update package list
sudo apt update -y

# Install Java 17 (OpenJDK)
sudo apt install -y openjdk-17-jdk wget tar

# Download and install Maven
cd /tmp
wget https://dlcdn.apache.org/maven/maven-3/3.9.11/binaries/apache-maven-3.9.11-bin.tar.gz

sudo tar -xzf apache-maven-3.9.11-bin.tar.gz -C /opt
sudo mv /opt/apache-maven-3.9.11 /opt/maven

# Setup environment variables
echo 'export M2_HOME=/opt/maven' | sudo tee /etc/profile.d/maven.sh
echo 'export PATH=${M2_HOME}/bin:${PATH}' | sudo tee -a /etc/profile.d/maven.sh

# Apply changes
source /etc/profile.d/maven.sh

# Verify Maven installation
mvn -version

