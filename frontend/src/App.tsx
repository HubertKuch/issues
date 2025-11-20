
import React, { useState } from 'react';
import { useIssues } from './hooks/useIssues';
import Header from './components/Header';
import IssueList from './components/IssueList';
import AddIssueModal from './components/AddIssueModal';

const App: React.FC = () => {
	const { issues, addIssue, updateIssueStatus } = useIssues();
	const [isModalOpen, setIsModalOpen] = useState(false);

	const handleAddIssue = (title: string, description: string) => {
		addIssue(title, description);
		setIsModalOpen(false);
	};

	return (
		<div className="bg-base-200 min-h-screen font-sans text-base-content">
			<Header onAddNewIssue={() => setIsModalOpen(true)} />
			<main className="p-4 md:p-8">
				<IssueList issues={issues} onUpdateStatus={updateIssueStatus} />
			</main>
			<AddIssueModal
				isOpen={isModalOpen}
				onClose={() => setIsModalOpen(false)}
				onSave={handleAddIssue}
			/>
		</div>
	);
};

export default App;
