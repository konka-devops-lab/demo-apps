#!/bin/bash

set -e

echo "Updating system..."
sudo dnf update -y

echo "Installing Java 17..."
sudo dnf install java-17-amazon-corretto -y

echo "Installing Maven..."
sudo dnf install maven -y

echo "Installing Fluent Bit..."
sudo dnf install -y https://packages.fluentbit.io/amazonlinux/amazonlinux/2/x86_64/fluent-bit-2.2.2-1.x86_64.rpm || true

# Enable Fluent Bit service
sudo systemctl enable fluent-bit

echo "Creating log directory..."
sudo mkdir -p /var/log/apps
sudo chown ec2-user:ec2-user /var/log/apps
sudo chmod 755 /var/log/apps

echo "AMI Setup Completed!"