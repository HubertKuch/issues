import { useState } from 'react';
import {type Issue, IssueStatus} from '../types';

const initialIssues: Issue[] = [
	{ id: 'a1b2c3d4-e5f6-7890-1234-567890abcdef', title: 'Implement User Authentication', description: 'Set up login and registration pages using JWT.', status: IssueStatus.TODO },
	{ id: 'b2c3d4e5-f6a7-8901-2345-67890abcdef1', title: 'Design Database Schema', description: 'Define tables for users, issues, and comments.', status: IssueStatus.TODO },
	{ id: 'c3d4e5f6-a7b8-9012-3456-7890abcdef12', title: 'Develop API Endpoints', description: 'Create RESTful endpoints for issue management.', status: IssueStatus.IN_PROGRESS },
	{ id: 'd4e5f6a7-b8c9-0123-4567-890abcdef123', title: 'Setup CI/CD Pipeline', description: 'Configure GitHub Actions for automated testing and deployment.', status: IssueStatus.DONE },
];

export const useIssues = () => {
	const [issues, setIssues] = useState<Issue[]>(initialIssues);

	const addIssue = (title: string, description: string) => {
		const newIssue: Issue = {
			id: crypto.randomUUID(),
			title,
			description,
			status: IssueStatus.TODO,
		};
		setIssues(prevIssues => [newIssue, ...prevIssues]);
	};

	const updateIssueStatus = (id: string, status: IssueStatus) => {
		setIssues(prevIssues =>
			prevIssues.map(issue =>
				issue.id === id ? { ...issue, status } : issue
			)
		);
	};

	return {
		issues,
		addIssue,
		updateIssueStatus,
	};
};
