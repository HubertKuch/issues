export enum IssueStatus {
	TODO = 'TODO',
	IN_PROGRESS = 'IN_PROGRESS',
	DONE = 'DONE',
}

export interface Issue {
	id: string;
	title: string;
	description: string;
	status: IssueStatus;
}

export interface Status {
	name: IssueStatus;
}
