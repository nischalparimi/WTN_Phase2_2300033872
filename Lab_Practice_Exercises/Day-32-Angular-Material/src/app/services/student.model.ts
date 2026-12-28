export interface StudentRecord { studentId: number; studentName: string; department: string; email: string; marks: number; }
export type StudentDraft = Omit<StudentRecord, 'studentId'>;
