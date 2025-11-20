import { IssueStatus } from './types';

export const STATUS_ORDER: IssueStatus[] = [IssueStatus.TODO, IssueStatus.IN_PROGRESS, IssueStatus.DONE];

export const STATUS_DETAILS: Record<IssueStatus, { title: string; color: string }> = {
	[IssueStatus.TODO]: {
		title: 'To Do',
		color: 'bg-blue-100 border-blue-400',
	},
	[IssueStatus.IN_PROGRESS]: {
		title: 'In Progress',
		color: 'bg-amber-100 border-amber-400',
	},
	[IssueStatus.DONE]: {
		title: 'Done',
		color: 'bg-green-100 border-green-400',
	},
};
