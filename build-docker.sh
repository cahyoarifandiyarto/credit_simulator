#!/bin/bash
echo "========== Building Credit Simulator Docker Image =========="

IMAGE_NAME="bca-digital/credit-simulator"
IMAGE_TAG="latest"
CONTAINER_NAME="credit-simulator"

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
    echo "Error: Docker is not running. Please start Docker first."
    exit 1
fi

# Build the Docker image
echo "Building Docker image: ${IMAGE_NAME}:${IMAGE_TAG}"
docker build -t "${IMAGE_NAME}:${IMAGE_TAG}" .

if [ $? -eq 0 ]; then
    echo "✅ Docker image built successfully!"
    echo ""
    echo "Image details:"
    docker images "${IMAGE_NAME}:${IMAGE_TAG}"
    echo ""
    echo "To run the container:"
    echo "  docker run -it --rm ${IMAGE_NAME}:${IMAGE_TAG}"
    echo ""
    echo "Or use docker-compose:"
    echo "  docker-compose up"
else
    echo "❌ Docker build failed!"
    exit 1
fi