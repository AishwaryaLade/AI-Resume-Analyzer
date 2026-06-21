import axios from "../api/axios";
import { ResumeResponse } from "../types/Resume";

export const uploadResume = async (
  file: File
): Promise<ResumeResponse> => {

  const formData = new FormData();

  formData.append("file", file);

  const response = await axios.post<ResumeResponse>(
    "/resume/upload",
    formData,
    {
      headers: {
        "Content-Type": "multipart/form-data",
      },
    }
  );

  return response.data;
};