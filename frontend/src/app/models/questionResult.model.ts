export interface QuestionResult {
    questionId: number;
    questionText: string;
    options: string[];
    selectedOption: string;
    correctOption: string;
    isCorrect: boolean;

}