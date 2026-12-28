interface Learner {
  studentId: number
  studentName: string
  department: string
  marks: number
  describe(): string
}

class Student implements Learner {
  constructor(
    public studentId: number,
    public studentName: string,
    public department: string,
    public marks: number,
  ) { }

  describe(): string {
    return `${this.studentName} (${this.department}) — ${this.marks} marks`
  }

  getResult(): 'Pass' | 'Fail' {
    return this.marks >= 40 ? 'Pass' : 'Fail'
  }
}

class ScholarshipStudent extends Student {
  constructor(studentId: number, studentName: string, department: string, marks: number, public scholarshipPercent: number) {
    super(studentId, studentName, department, marks)
  }

  override describe(): string {
    return `${super.describe()} · scholarship ${this.scholarshipPercent}%`
  }
}

const students: Learner[] = [
  new Student(1, 'Asha Rao', 'Computer Science', 88),
  new Student(2, 'Rahul Das', 'Information Technology', 76),
  new ScholarshipStudent(3, 'Meera Shah', 'Electronics', 91, 20),
]

function average(values: number[]): number {
  return values.length ? values.reduce((total, value) => total + value, 0) / values.length : 0
}

console.log('Student results')
for (const student of students) {
  if (student.marks >= 80) console.log(`High scorer: ${student.studentName}`)
  const result = student.marks >= 40 ? 'Pass' : 'Fail'
  console.log(`${student.describe()} — ${result}`)
}
console.log(`Class average: ${average(students.map((student) => student.marks)).toFixed(1)}`)
