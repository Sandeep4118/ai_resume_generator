const axios = require('axios');

const API_BASE_URL = "http://localhost:8080";
const API_ENDPOINT = "/api/v1/resume/generate";

async function testBackendConnectivity() {
    console.log('🔍 Testing Backend Connectivity...\n');
    
    // Test 1: Health Check
    try {
        console.log('1. Testing health endpoint...');
        const healthResponse = await axios.get(`${API_BASE_URL}/api/v1/resume/health`);
        console.log('✅ Health check passed:', healthResponse.data);
    } catch (error) {
        console.log('❌ Health check failed:', error.message);
        if (error.code === 'ECONNREFUSED') {
            console.log('💡 Backend server is not running. Please start it with:');
            console.log('   cd resume-ai-backend && ./mvnw spring-boot:run');
            return;
        }
    }
    
    // Test 2: API Endpoint
    try {
        console.log('\n2. Testing resume generation endpoint...');
        const testData = {
            userDescription: "I am a software developer with 3 years of experience in Java and Spring Boot. I have worked on web applications and REST APIs."
        };
        
        const response = await axios.post(`${API_BASE_URL}${API_ENDPOINT}`, testData, {
            timeout: 30000,
            headers: {
                'Content-Type': 'application/json'
            }
        });
        
        console.log('✅ API endpoint test passed');
        console.log('Response status:', response.status);
        console.log('Response structure:', Object.keys(response.data));
        
        if (response.data && response.data.data) {
            console.log('✅ Response contains expected data structure');
        } else {
            console.log('⚠️ Response structure may be unexpected');
        }
        
    } catch (error) {
        console.log('❌ API endpoint test failed:', error.message);
        if (error.response) {
            console.log('Error status:', error.response.status);
            console.log('Error data:', error.response.data);
        }
    }
    
    console.log('\n🎯 Backend connectivity test completed!');
}

// Run the test
testBackendConnectivity().catch(console.error);
