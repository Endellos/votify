#!/bin/bash

# Initialize our own variables
instance_name=""
compose_path=""
key_path=""

# Read the options
while getopts "i:c:k:" opt; do
  case $opt in
    i) instance_name="$OPTARG" ;;
    c) compose_path="$OPTARG" ;;
    k) key_path="$OPTARG" ;;
    \?) echo "Invalid option -$OPTARG" >&2 ;;
  esac
done

# Check if the user provided all required fields
if [[ -z "$instance_name" || -z "$compose_path" || -z "$key_path" ]]; then
  echo "Please provide the instance name (-i), Docker Compose file path (-c), and service account key path (-k)."
  exit 1
fi

# Upload the Docker Compose file and the service key
gcloud compute ssh $instance_name --command "mkdir -p ~/votify_app/"
gcloud compute scp $compose_path $instance_name:~/votify_app/docker-compose.yml
gcloud compute scp $key_path $instance_name:~

# Deploy the website and run it using Docker Compose
gcloud compute ssh $instance_name --command "bash -s" <<'EOF'
cd ~/votify_app/
docker-compose up -d
EOF

