export interface StudentRecord {
  id: number;
  name: string;
  department: string;
  email: string;
}

export type StudentDraft = Omit<StudentRecord, 'id'>;
