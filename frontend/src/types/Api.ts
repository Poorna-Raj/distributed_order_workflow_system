export interface ApiError {
  message: string;
  status: number;
  error: string;
  path: string;
  timestamp: string;
}
