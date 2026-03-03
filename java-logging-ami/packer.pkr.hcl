packer {
  required_plugins {
    amazon = {
      source  = "github.com/hashicorp/amazon"
      version = ">= 1.2.0"
    }
  }
}

variable "region" {
  default = "ap-south-1"
}

source "amazon-ebs" "java_ami" {
  region                  = var.region
  instance_type           = "t3.micro"
  ssh_username            = "ec2-user"
  ami_name                = "java-logging-ami-{{timestamp}}"
  associate_public_ip_address = true

  source_ami_filter {
    filters = {
      name                = "al2023-ami-*-x86_64"
      root-device-type    = "ebs"
      virtualization-type = "hvm"
    }
    owners      = ["amazon"]
    most_recent = true
  }
}

build {
  name    = "java-logging-ami-build"
  sources = ["source.amazon-ebs.java_ami"]

  provisioner "shell" {
    script = "install.sh"
  }
}