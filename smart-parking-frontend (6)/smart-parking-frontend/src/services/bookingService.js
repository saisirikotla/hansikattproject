import axiosInstance from '../api/axiosInstance';

const API_URL = '/api/bookings';

const bookingService = {
  // Get user's bookings
  getMyBookings: async () => {
    const response = await axiosInstance.get(`${API_URL}/my`);
    return response.data;
  },

  // Get all bookings (admin)
  getAllBookings: async () => {
    const response = await axiosInstance.get(API_URL);
    return response.data;
  },

  // Create a booking
  createBooking: async (bookingData) => {
    const response = await axiosInstance.post(API_URL, bookingData);
    return response.data;
  },

  // Update booking status
  updateBookingStatus: async (bookingId, status) => {
    const response = await axiosInstance.put(`${API_URL}/${bookingId}/status`, { status });
    return response.data;
  },

  // Cancel a booking
  cancelBooking: async (bookingId) => {
    const response = await axiosInstance.delete(`${API_URL}/${bookingId}`);
    return response.data;
  }
};

export default bookingService;
