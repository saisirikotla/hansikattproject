import axiosInstance from '../api/axiosInstance';

const API_URL = '/api/parking-slots';

const parkingSlotService = {
  // Get all parking slots
  getAllSlots: async () => {
    const response = await axiosInstance.get(API_URL);
    return response.data;
  },

  // Get available slots
  getAvailableSlots: async () => {
    const response = await axiosInstance.get(`${API_URL}/available`);
    return response.data;
  },

  // Get slot details
  getSlotById: async (slotId) => {
    const response = await axiosInstance.get(`${API_URL}/${slotId}`);
    return response.data;
  }
};

export default parkingSlotService;
