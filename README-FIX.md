# Jenkins-K8S Fix Pack — Mohit Gadilohar

## Build ka fail zala?

Tuzi pipeline `mvn clean compile` chalavli, pan repo chya root madhe
**`pom.xml` navhta** ani Java app cha code pan navhta. Repo madhe fakt
folders hote — `00-tools-environment`, `01-code-checkout`, ... 
`06-deploy-kubernetes`. Maven la `pom.xml` shivay build karta yet nahi,
mhanun error aala: *"there is no POM in this directory"*.

Ha pack tya problem cha fix aahe: sample Spring Boot Java app +
`pom.xml` + `Jenkinsfile` + Dockerfile + Kubernetes files.

## Kay upload karaycha?

ZIP unzip kar ani he sagle files repo chya **ROOT** madhe upload kar
(jithe `00-tools-environment` folder aahe, tyach level var).
June folders delete karu nako, te tashech thev.

```
pom.xml
Jenkinsfile
Dockerfile
src/main/java/com/mohit/app/MyK8sAppApplication.java
src/main/java/com/mohit/app/HomeController.java
src/main/resources/application.properties
src/test/java/com/mohit/app/MyK8sAppApplicationTests.java
k8s/deployment.yaml
k8s/service.yaml
```

GitHub var: repo open kar -> **Add file -> Upload files** -> files/folders
drag kar -> **Commit changes**. (`src` ani `k8s` folder sahit upload kar.)

Kinva laptop terminal varun:

```
git clone https://github.com/mohitlohar1555-oss/Jenkins-K8S-Deployment.git
cd Jenkins-K8S-Deployment
```
Mag ZIP madhle files ithe copy kar, mag:
```
git add .
git commit -m "add spring boot app, pom.xml, Jenkinsfile, docker and k8s files"
git push
```

## Jenkins job settings

1. Jenkins madhe tuza job `my k8s app` open kar -> **Configure**.
2. **Pipeline** section madhe:
   - Definition: **Pipeline script from SCM**
   - SCM: **Git**
   - Repository URL: `https://github.com/mohitlohar1555-oss/Jenkins-K8S-Deployment.git`
   - Branch: `*/main`
   - Script Path: `Jenkinsfile`
3. Tools check kar: **Manage Jenkins -> Tools**
   - JDK name = `jdk`
   - Maven name = `maven3`
   (Tuzya log madhe he donhi already barobar aahet.)
4. **Save** -> **Build Now**.

## Expected stages (success zala tar)

1. **Git Checkout** — code download hoil
2. **Code Compile** — `mvn clean compile` PASS
3. **Code Build** — test + `target/app.jar` tayar
4. **Docker Build** — `my-k8s-app:latest` image tayar
   (Jenkins var Docker nasel tar WARNING yeil, pipeline fail honar nahi)
5. **Deploy to Kubernetes** — `kubectl apply -f k8s/`
   (kubectl nasel tar WARNING yeil, pipeline fail honar nahi)

Shevti **Finished: SUCCESS** disayla pahije.

## App check kasa karaycha?

Kubernetes cluster var (minikube / kubeadm / EKS):

```
kubectl get pods
kubectl get svc
```

- Minikube asel tar: `minikube service my-k8s-app-service`
- NodePort: browser madhe `http://<node-ip>:30080`
- Home page var disel: **"Hello from Mohit Gadilohar — Jenkins + Kubernetes Deployment"**
- Health: `http://<node-ip>:30080/health` -> `{"status":"UP",...}`

Local test (Docker asel tar):

```
mvn clean package
docker build -t my-k8s-app:latest .
docker run -p 8080:8080 my-k8s-app:latest
```
Mag browser: `http://localhost:8080`

## Common errors

**1. `permission denied` Docker error**
Jenkins user la Docker permission nahi.
```
sudo usermod -aG docker jenkins
sudo systemctl restart jenkins
```

**2. `kubectl: command not found`**
Jenkins server var kubectl install kar ani cluster connect kar
(`~/.kube/config` file Jenkins user kade pahije).
To paryant pipeline WARNING deil, fail honar nahi.

**3. Pod `ImagePullBackOff` / `ErrImagePull`**
Kubernetes la `my-k8s-app:latest` image sapdat nahi.
- Minikube: image minikube madhe load kar:
  `minikube image load my-k8s-app:latest`
- Kinva DockerHub var push kar (Jenkinsfile madhe OPTIONAL stage aahe,
  tithe tuza DockerHub username tak ani `k8s/deployment.yaml` madhe
  image name badal: `YOUR-DOCKERHUB-USERNAME/my-k8s-app:latest`)

**4. Port already in use (8080 / 30080)**
Dusra app tyach port var chalu aahe. To band kar kinva port badal.

## DockerHub push (optional, nantar)

Jenkinsfile madhe `Docker Push` stage comment madhe aahe.
Vaparaycha asel tar:
1. `DOCKERHUB_USER` madhe tuza DockerHub username tak.
2. Jenkins -> Manage Jenkins -> Credentials -> Add ->
   Username with password, ID = `dockerhub-creds`.
3. Stage bhovati che `/*` ani `*/` kadh.
Password kadhihi code madhe lihu nako — fakt Jenkins Credentials madhe thev.
