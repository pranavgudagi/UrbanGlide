import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// ===== USER API =====
export const userAPI = {
  register: (data) => api.post('/users/register', data),
  login: (data) => api.post('/users/login', data),
  getAll: () => api.get('/users'),
  getById: (id) => api.get(`/users/${id}`),
  update: (id, data) => api.put(`/users/${id}`, data),
};

// ===== DRIVER API =====
export const driverAPI = {
  register: (data) => api.post('/drivers/register', data),
  login: (data) => api.post('/drivers/login', data),
  getAll: () => api.get('/drivers'),
  getAvailable: () => api.get('/drivers/available'),
  getById: (id) => api.get(`/drivers/${id}`),
  updateAvailability: (id, isAvailable) => api.patch(`/drivers/${id}/availability`, { isAvailable }),
  updateLocation: (id, latitude, longitude) => api.patch(`/drivers/${id}/location`, { latitude, longitude }),
};

// ===== RIDE API =====
export const rideAPI = {
  request: (data) => api.post('/rides/request', data),
  accept: (rideId, driverId) => api.post(`/rides/${rideId}/accept`, { driverId }),
  start: (rideId, driverId) => api.post(`/rides/${rideId}/start`, { driverId }),
  end: (rideId, driverId, distance) => api.post(`/rides/${rideId}/end`, { driverId, distance }),
  pay: (rideId) => api.post(`/rides/${rideId}/pay`),
  cancel: (rideId) => api.post(`/rides/${rideId}/cancel`),
  getById: (rideId) => api.get(`/rides/${rideId}`),
  getByUser: (userId) => api.get(`/rides/user/${userId}`),
  getByDriver: (driverId) => api.get(`/rides/driver/${driverId}`),
  getAll: () => api.get('/rides'),
  rate: (rideId, data) => api.post(`/rides/${rideId}/rate`, data),
};

export default api;
