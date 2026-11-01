import axios from 'axios';

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || '/api';

const axiosClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: 60000,
});

axiosClient.interceptors.response.use(
  (response) => response.data,
  (error) => {
    console.error('API Call Error:', error.response || error.message);
    let message = error.response?.data?.message;
    if (!message) {
      if (error.code === 'ECONNABORTED' || error.message?.includes('timeout')) {
        message = 'The server is waking up from idle. Please tap Retry Connection.';
      } else if (!error.response) {
        message = 'Unable to connect to the server. Please tap Retry Connection.';
      } else {
        message = 'An unexpected server error occurred';
      }
    }
    const customError = {
      message,
      status: error.response?.status || 500,
    };
    return Promise.reject(customError);
  }
);

export default axiosClient;
