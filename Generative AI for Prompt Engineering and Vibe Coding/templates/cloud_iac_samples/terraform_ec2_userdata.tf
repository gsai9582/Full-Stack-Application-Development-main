# Terraform EC2 + userdata (sample)
resource "aws_instance" "app" {
  ami                    = var.ami_id
  instance_type          = var.instance_type
  user_data              = var.user_data
  vpc_security_group_ids = [var.sg_id]

  tags = {
    Name = "ai-generated-app"
  }
}

