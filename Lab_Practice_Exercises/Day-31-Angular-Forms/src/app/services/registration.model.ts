export interface RegistrationForm {
  studentName: string;
  rollNumber: string;
  email: string;
  department: string;
  gender: string;
  marks: number;
}
export interface StudentCreated { studentId: number; studentName: string; department: string; email: string; marks: number; }
export type StudentApiPayload = Pick<StudentCreated, 'studentName' | 'department' | 'email' | 'marks'>;
