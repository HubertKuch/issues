import React, { useState, useEffect } from 'react';
import { IssueStatus, type Status } from '../types';

interface AddIssueModalProps {
	isOpen: boolean;
	onClose: () => void;
	onSave: (title: string, description: string, status: IssueStatus) => void;
	allStatuses: Status[];
}

const AddIssueModal: React.FC<AddIssueModalProps> = ({ isOpen, onClose, onSave, allStatuses }) => {
	const [title, setTitle] = useState('');
	const [description, setDescription] = useState('');
	const [selectedStatus, setSelectedStatus] = useState<IssueStatus>(IssueStatus.TODO);

	useEffect(() => {
		if (isOpen) {
			const modal = document.getElementById('add_issue_modal') as HTMLDialogElement;
			modal?.showModal();
		} else {
			const modal = document.getElementById('add_issue_modal') as HTMLDialogElement;
			modal?.close();
		}
	}, [isOpen]);

	useEffect(() => {
		if (!isOpen) {
			setTitle('');
			setDescription('');
			setSelectedStatus(IssueStatus.TODO);
		}
	}, [isOpen]);

	const handleSave = () => {
		if (title.trim() && description.trim()) {
			onSave(title, description, selectedStatus);
		}
	};

	const handleClose = (e: React.MouseEvent<HTMLButtonElement>) => {
		e.preventDefault();
		onClose();
	}

	return (
		<dialog id="add_issue_modal" className="modal">
			<div className="modal-box">
				<h3 className="font-bold text-lg">Add New Issue</h3>
				<form method="dialog" className="py-4 space-y-4">
					<div>
						<label className="label">
							<span className="label-text">Title</span>
						</label>
						<input
							type="text"
							placeholder="Enter issue title"
							className="input input-bordered w-full"
							value={title}
							onChange={(e) => setTitle(e.target.value)}
						/>
					</div>
					<div>
						<label className="label">
							<span className="label-text">Description</span>
						</label>
						<textarea
							className="textarea textarea-bordered w-full"
							placeholder="Describe the issue"
							rows={4}
							value={description}
							onChange={(e) => setDescription(e.target.value)}
						></textarea>
					</div>
					<div>
						<label className="label">
							<span className="label-text">Status</span>
						</label>
						<select
							className="select select-bordered w-full"
							value={selectedStatus}
							onChange={(e) => setSelectedStatus(e.target.value as IssueStatus)}
						>
							{allStatuses.map((status) => (
								<option key={status.name} value={status.name}>
									{status.name.replace(/_/g, ' ')}
								</option>
							))}
						</select>
					</div>
					<div className="modal-action">
						<button className="btn btn-ghost" onClick={handleClose}>Cancel</button>
						<button className="btn btn-primary" onClick={handleSave} disabled={!title.trim() || !description.trim()}>
							Save Issue
						</button>
					</div>
				</form>
			</div>
			<form method="dialog" className="modal-backdrop">
				<button onClick={onClose}>close</button>
			</form>
		</dialog>
	);
};

export default AddIssueModal;