import React from 'react';
import { type Issue, IssueStatus } from '../types';
import { STATUS_DETAILS } from '../constants';
import {InlineIcon} from "@iconify/react";

interface IssueTableProps {
	issues: Issue[];
	onUpdateStatus: (id: string, status: IssueStatus) => void;
}

const IssueTable: React.FC<IssueTableProps> = ({ issues, onUpdateStatus }) => {
	return (
		<div className="overflow-x-auto bg-base-100 rounded-lg shadow-sm p-4">
			<table className="table w-full">
				<thead>
				<tr>
					<th>Title</th>
					<th>Description</th>
					<th>Status</th>
					<th>Actions</th>
				</tr>
				</thead>
				<tbody>
				{issues.length > 0 ? (
					issues.map(issue => (
						<tr key={issue.id}>
							<td className="font-semibold">{issue.title}</td>
							<td className="text-sm text-base-content/80">{issue.description}</td>
							<td>
								<div className={`badge badge-outline ${STATUS_DETAILS[issue.status].color.split(' ')[0].replace('bg', 'text').replace('-100', '-500')} ${STATUS_DETAILS[issue.status].color.split(' ')[1].replace('border', 'border')}`}>
									{STATUS_DETAILS[issue.status].title}
								</div>
							</td>
							<td>
								<div className="dropdown dropdown-end">
									<button tabIndex={0} role="button" className="btn btn-ghost btn-circle btn-sm">
										<InlineIcon icon={"mdi:dots-horizontal"} className={"text-lg"} />
									</button>
									<ul tabIndex={0} className="dropdown-content z-[99999] menu p-2 shadow bg-base-100 rounded-box w-40">
										<li className="menu-title text-xs"><span>Move to</span></li>
										{Object.values(IssueStatus).filter(s => s !== issue.status).map(status => (
											<li key={status}>
												<a onClick={() => onUpdateStatus(issue.id, status)}>
													{STATUS_DETAILS[status].title}
												</a>
											</li>
										))}
									</ul>
								</div>
							</td>
						</tr>
					))
				) : (
					<tr>
						<td colSpan={4} className="text-center text-base-content/50 py-4">
							No issues found.
						</td>
					</tr>
				)}
				</tbody>
			</table>
		</div>
	);
};

export default IssueTable;