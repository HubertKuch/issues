import React, { useState } from 'react';
import { useIssues } from './hooks/useIssues';
import Header from './components/Header';
import IssueTable from './components/IssueTable'; // Changed from IssueList
import AddIssueModal from './components/AddIssueModal';
import { IssueStatus } from './types'; // Import IssueStatus for type safety

const App: React.FC = () => {
	const {
		issues,
		allStatuses,
		filteredStatus,
		setFilteredStatus,
		addIssue,
		updateIssueStatus,
		loading,
		error,
	} = useIssues();

	const [isModalOpen, setIsModalOpen] = useState(false);

	const handleAddIssue = (title: string, description: string, status: IssueStatus) => {
		addIssue(title, description, status);
		setIsModalOpen(false);
	};

	if (loading) {
		return (
			<div className="flex items-center justify-center min-h-screen text-lg text-base-content">
				Loading issues and statuses...
			</div>
		);
	}

	if (error) {
		return (
			<div className="flex items-center justify-center min-h-screen text-lg text-error">
				Error: {error}
			</div>
		);
	}

	return (
		<div className="bg-base-200 min-h-screen font-sans text-base-content">
			<Header onAddNewIssue={() => setIsModalOpen(true)} />
			<main className="p-4 md:p-8">
				<div className="mb-6 flex justify-between items-center">
					<h1 className="text-2xl font-bold">Issue Tracker</h1>
					<div className="form-control">
						<label className="label">
							<span className="label-text mr-2">Filter by Status:</span>
						</label>
						<select
							className="select select-bordered w-full max-w-xs"
							value={filteredStatus}
							onChange={(e) => setFilteredStatus(e.target.value as IssueStatus | 'ALL')}
						>
							<option value="ALL">All</option>
							{allStatuses.map((status) => (
								<option key={status.name} value={status.name}>
									{status.name.replace(/_/g, ' ')}
								</option>
							))}
						</select>
					</div>
				</div>

				<IssueTable issues={issues} onUpdateStatus={updateIssueStatus} />
			</main>
			<AddIssueModal
				isOpen={isModalOpen}
				onClose={() => setIsModalOpen(false)}
				onSave={handleAddIssue}
				allStatuses={allStatuses} // Pass allStatuses to the modal
			/>
		</div>
	);
};

export default App;