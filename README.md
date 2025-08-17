# 🤖 AI-Based Resume Generator

A modern, AI-powered resume generator that creates professional resumes using advanced natural language processing. Built with Spring Boot backend and vanilla JavaScript frontend.

## 🚀 Features

- **AI-Powered Resume Generation**: Uses advanced AI models to generate professional resumes
- **Interactive Form Builder**: Edit and customize generated resumes
- **PDF Export**: Download resumes as professional PDF files
- **Modern UI**: Beautiful, responsive design with animations
- **Real-time Preview**: See changes instantly as you edit
- **Mobile Friendly**: Works perfectly on all devices

## 🏗️ Architecture

### Frontend (Vanilla JavaScript)
- **HTML5**: Semantic markup with modern features
- **CSS3**: Advanced styling with animations and responsive design
- **JavaScript**: ES6+ with async/await for API communication
- **Libraries**: Axios, HTML2Canvas, jsPDF, Particles.js, AOS

### Backend (Spring Boot)
- **Java 21**: Latest LTS version
- **Spring Boot 3.4.2**: Modern framework with auto-configuration
- **Spring AI**: Integration with AI models (Ollama/OpenAI)
- **Maven**: Dependency management and build tool

## 📋 Prerequisites

### Backend Requirements
- **Java 21** or higher
- **Maven** 3.6+ or use the included Maven wrapper
- **Ollama** (for local AI processing) or OpenAI API key

### Frontend Requirements
- **Modern web browser** (Chrome, Firefox, Safari, Edge)
- **Node.js** (optional, for testing)

## 🛠️ Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd ai_based_resume_generator
```

### 2. Backend Setup

#### Option A: Using Maven Wrapper (Recommended)
```bash
cd resume-ai-backend
./mvnw spring-boot:run
```

#### Option B: Using System Maven
```bash
cd resume-ai-backend
mvn spring-boot:run
```

#### Option C: Build and Run JAR
```bash
cd resume-ai-backend
./mvnw clean package
java -jar target/resume-ai-backend-0.0.1-SNAPSHOT.jar
```

### 3. AI Model Setup

#### For Ollama (Local AI)
1. Install Ollama: https://ollama.ai/
2. Pull the model:
```bash
ollama pull deepseek-r1:latest
```
3. The backend will automatically use this model

#### For OpenAI (Cloud AI)
1. Get an OpenAI API key
2. Uncomment and configure in `application.properties`:
```properties
spring.ai.openai.api-key=your-api-key-here
```
3. Comment out the Ollama configuration

### 4. Frontend Setup
```bash
# Open index.html in your browser
# Or use a local server:
python -m http.server 8000
# Then visit: http://localhost:8000
```

## 🧪 Testing

### Backend Connectivity Test
```bash
# Using Node.js test script
node test-backend.js

# Or open connectivity-test.html in browser
```

### Manual Testing
1. Start the backend server
2. Open `index.html` in browser
3. Click "Generate Resume"
4. Enter a description and test the workflow

## 🔧 Configuration

### Backend Configuration (`application.properties`)
```properties
# Server configuration
server.port=8080
spring.application.name=resume-ai-backend

# AI Model configuration
spring.ai.ollama.chat.model=deepseek-r1:latest
# spring.ai.openai.api-key=your-key-here

# Actuator endpoints
management.endpoints.web.exposure.include=health,info
management.endpoint.health.show-details=always

# Logging
logging.level.com.resume.backend=DEBUG
logging.level.org.springframework.web=DEBUG

# CORS
spring.web.cors.allowed-origins=*
spring.web.cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS
spring.web.cors.allowed-headers=*
```

### Frontend Configuration (`script.js`)
```javascript
// API Configuration
const API_BASE_URL = "http://localhost:8080";
const API_ENDPOINT = "/api/v1/resume/generate";
```

## 📡 API Endpoints

### Health Check
```
GET /api/v1/resume/health
```

### Generate Resume
```
POST /api/v1/resume/generate
Content-Type: application/json

{
  "userDescription": "Your professional description here..."
}
```

### Response Format
```json
{
  "data": {
    "personalInformation": {
      "fullName": "Generated Name",
      "email": "",
      "phoneNumber": "",
      "location": "",
      "linkedin": "",
      "gitHub": "",
      "portfolio": ""
    },
    "summary": "Professional summary...",
    "skills": [...],
    "experience": [...],
    "education": [...],
    "certifications": [...],
    "projects": [...],
    "languages": [...],
    "interests": [...]
  },
  "think": "AI reasoning process..."
}
```

## 🚨 Troubleshooting

### Common Issues

#### 1. Backend Won't Start
**Error**: `Port 8080 already in use`
**Solution**:
```bash
# Find process using port 8080
netstat -ano | findstr :8080  # Windows
lsof -i :8080                 # Mac/Linux

# Kill the process
taskkill /PID <process_id> /F  # Windows
kill -9 <process_id>           # Mac/Linux
```

#### 2. AI Model Not Found
**Error**: `Model not found`
**Solution**:
```bash
# For Ollama
ollama pull deepseek-r1:latest

# For OpenAI
# Ensure API key is set in application.properties
```

#### 3. CORS Issues
**Error**: `CORS policy violation`
**Solution**: Backend already has CORS configured. Check if backend is running on correct port.

#### 4. Frontend Can't Connect
**Error**: `ECONNREFUSED`
**Solution**:
1. Ensure backend is running on port 8080
2. Check firewall settings
3. Verify API_BASE_URL in script.js

#### 5. PDF Generation Fails
**Error**: `Error generating PDF`
**Solution**:
1. Check browser console for errors
2. Ensure all required libraries are loaded
3. Try refreshing the page

### Debug Mode
Enable debug logging in `application.properties`:
```properties
logging.level.com.resume.backend=DEBUG
logging.level.org.springframework.web=DEBUG
```

## 📁 Project Structure

```
ai_based_resume_generator/
├── index.html                    # Main frontend file
├── styles.css                    # Enhanced CSS styles
├── script.js                     # Frontend JavaScript logic
├── connectivity-test.html        # Backend connectivity test
├── test-backend.js              # Node.js backend test
├── README.md                    # This file
├── CONNECTIVITY_CHECK.md        # Connectivity documentation
└── resume-ai-backend/           # Spring Boot backend
    ├── src/main/java/com/resume/backend/
    │   ├── controller/
    │   │   └── ResumeController.java
    │   ├── service/
    │   │   ├── ResumeService.java
    │   │   └── ResumeServiceImpl.java
    │   ├── ResumeRequest.java
    │   └── ResumeAiBackendApplication.java
    ├── src/main/resources/
    │   ├── application.properties
    │   └── resume_prompt.txt
    └── pom.xml
```

## 🎯 Usage Guide

### 1. Generate Resume
1. Open the application in your browser
2. Click "Generate Resume"
3. Enter a detailed description of your experience
4. Click "Generate Resume" button
5. Wait for AI processing (usually 10-30 seconds)

### 2. Edit Resume
1. After generation, you'll see a form with the AI-generated content
2. Edit any fields as needed
3. Add/remove sections using the dynamic form controls
4. Click "Preview Resume" to see the final result

### 3. Download PDF
1. In the preview mode, click "Download PDF"
2. The resume will be converted to PDF and downloaded
3. File will be named: `{name}_{date}.pdf`

## 🔒 Security Considerations

- **CORS**: Configured for development. Restrict origins for production
- **Input Validation**: Backend validates all inputs
- **Error Handling**: Comprehensive error handling prevents information leakage
- **API Keys**: Store securely in environment variables for production

## 🚀 Deployment

### Backend Deployment
1. Build the JAR:
```bash
./mvnw clean package
```

2. Deploy to your preferred platform:
   - **Heroku**: Use the generated JAR
   - **AWS**: Use Elastic Beanstalk or EC2
   - **Docker**: Create a Dockerfile

### Frontend Deployment
1. Update `API_BASE_URL` in `script.js` to point to your deployed backend
2. Deploy static files to:
   - **Netlify**: Drag and drop the folder
   - **Vercel**: Connect your repository
   - **GitHub Pages**: Push to gh-pages branch

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

If you encounter issues:

1. Check the troubleshooting section above
2. Review the connectivity test results
3. Check browser console for errors
4. Verify backend logs for issues
5. Create an issue with detailed error information

## 🔄 Updates

- **v1.0.0**: Initial release with AI-powered resume generation
- **v1.1.0**: Added PDF export and improved UI
- **v1.2.0**: Enhanced error handling and connectivity

---

**Happy Resume Building! 🎉**
