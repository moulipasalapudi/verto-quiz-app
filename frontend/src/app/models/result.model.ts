import { QuestionResult } from "./questionResult.model";

export interface Result{
    score: number;
    total:number;
    totalQuestions: number;
    questionResults: QuestionResult[];

}