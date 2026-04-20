// This block runs when you call terraformPlan() in your Jenkinsfile
def call(String environment = 'dev') {
    echo "Running Terraform Plan for the ${environment} environment..."
    
    // You can embed standard Jenkins steps like 'sh' inside these functions
    sh 'terraform init'
    sh "terraform plan -var='environment=${environment}' -out=tfplan"
}
