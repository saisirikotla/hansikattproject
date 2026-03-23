import axiosInstance from '../api/axiosInstance';

const API_URL = '/api/vehicles';

const vehicleService = {
  // Get user's vehicles
  getMyVehicles: async () => {
    const response = await axiosInstance.get(`${API_URL}/my`);
    return response.data;
  },

  // Get all vehicles (admin)
  getAllVehicles: async () => {
    const response = await axiosInstance.get(API_URL);
    return response.data;
  },

  // Add a new vehicle
  addVehicle: async (vehicleData) => {
    const response = await axiosInstance.post(API_URL, vehicleData);
    return response.data;
  },

  // Delete a vehicle
  deleteVehicle: async (vehicleId) => {
    const response = await axiosInstance.delete(`${API_URL}/${vehicleId}`);
    return response.data;
  }
};

export default vehicleService;
