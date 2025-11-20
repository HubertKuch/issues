import React from 'react';
import {InlineIcon} from "@iconify/react";

interface HeaderProps {
	onAddNewIssue: () => void;
}

const Header: React.FC<HeaderProps> = ({ onAddNewIssue }) => {
	return (
		<header className="navbar bg-base-100 shadow-sm sticky top-0 z-30 px-4 md:px-8">
			<div className="flex-1">
				<div className="flex items-center gap-2">
					<InlineIcon icon={"ph:bug-droid-duotone"} className={"text-3xl text-primary"} />
					<span className="text-xl font-bold">Issue Tracker</span>
				</div>
			</div>
			<div className="flex-none">
				<button className="btn btn-primary btn-sm md:btn-md" onClick={onAddNewIssue}>
					<InlineIcon icon={"mdi:plus"} className={"text-lg"} />
					New Issue
				</button>
			</div>
		</header>
	);
};

export default Header;
