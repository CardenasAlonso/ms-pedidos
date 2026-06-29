--- Para iniciar k8s ---
kubectl version
minikube status
minikube start

--- crear la imagen ---
cd ms-pedidos
docker build -t cardenastrujilloalonso/hancel-cardenas-05-ms-pedidos:latest .
docker login -u cardenastrujilloalonso
docker push cardenastrujilloalonso/hancel-cardenas-05-ms-pedidos:latest
cd manifest

--- crear los manifiestos ---
kubectl apply -f hancel-cardenas-05-namespace-pedidos.yml
kubectl config set-context --current --namespace=hancel-cardenas-05-namespace-pedidos
kubectl apply -f hancel-cardenas-05-secret-pedidos.yml
kubectl apply -f hancel-cardenas-05-deployment-pedidos.yml
kubectl apply -f hancel-cardenas-05-service-pedidos.yml

--- verificar que los manifiestos se hayan creado ---
kubectl get all,secrets -n hancel-cardenas-05-namespace-pedidos
kubectl get pods -n hancel-cardenas-05-namespace-pedidos
kubectl rollout status deployment/hancel-cardenas-05-deployment-pedidos -n hancel-cardenas-05-namespace-pedidos
kubectl logs -f deployment/hancel-cardenas-05-deployment-pedidos -n hancel-cardenas-05-namespace-pedidos

--- direccionar el microservicio ---
kubectl port-forward service/hancel-cardenas-05-service-pedidos 8082:8082 -n hancel-cardenas-05-namespace-pedidos

--- eliminar todo lo relacionado de k8s con el siguiente comando ---
kubectl delete namespace hancel-cardenas-05-namespace-pedidos
minikube delete
