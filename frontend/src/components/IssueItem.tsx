
import React from 'react';
import { type Issue, IssueStatus } from '../types';
import { STATUS_ORDER, STATUS_DETAILS } from '../constants';
import {InlineIcon} from "@iconify/react";

interface IssueItemProps {
	issue: Issue;
	onUpdateStatus: (id: string, status: IssueStatus) => void;
}

const IssueItem: React.FC<IssueItemProps> = ({ issue, onUpdateStatus }) => {
	const availableStatuses = STATUS_ORDER.filter(s => s !== issue.status);

	return (
		<div className="card bg-base-200/50 shadow-md hover:shadow-lg transition-shadow duration-300">
			<div className="card-body p-4">
				<div className="flex justify-between items-start">
					<h3 className="card-title text-base font-semibold">{issue.title}</h3>
					<div className="dropdown dropdown-end">
						<button tabIndex={0} role="button" className="btn btn-ghost btn-circle btn-xs">
							<InlineIcon icon={"mdi:dots-horizontal"} className={"text-lg"} />
						</button>
						<ul tabIndex={0} className="dropdown-content z-[1] menu p-2 shadow bg-base-100 rounded-box w-40">
							<li className="menu-title text-xs"><span>Move to</span></li>
							{availableStatuses.map(status => (
								<li key={status}>
									<a onClick={() => onUpdateStatus(issue.id, status)}>
										{STATUS_DETAILS[status].title}
									</a>
								</li>
							))}
						</ul>
					</div>
				</div>
				<p className="text-sm text-base-content/80 leading-relaxed">{issue.description}</p>
			</div>
		</div>
	);
};

export default IssueItem;
