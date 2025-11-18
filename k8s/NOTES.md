# Plain k8

Get current context:

`kubectl config current-context`

Load image into kind:

`kind load docker-image <image>:<tag> --name <cluster>`

Apply configurations:

`kubectl apply -f k8s/postgres`

Delete configurations:

`kubectl delete -f k8s/postgres`

Check out stuff:

`kubectl get all / pods / pvc / svc ... -n <namespace>`

Checks logs:

`kubectl logs <pod-id>`

Port-forwarding:

`kubectl port-forward svc/demo-frontend <localhost-port>:<service-port>`

Clean:

`kubectl delete all --all`

# Helm

Init:

`helm create <name>`

Apply release:

`helm install postgres k8s/postgres (--dry-run --debug)`

Shutdown:

`helm uninstall postgres`

View releases:

`helm list`

Show applied manifest files:

`helm get manifest <release-name>`

Update existing release:

`helm upgrade <release-name> <chart-path>`

Rollback existing release:

`helm rollback <release-name> <revision-number>`

View history:

`helm history <release>`

Adding remote helm charts:

`helm repo add bitnami https://charts.bitnami.com/bitnami` (add repository)
`helm pull bitnami/postgresql --untar` (pull helm chart and unpack the .tgz)
