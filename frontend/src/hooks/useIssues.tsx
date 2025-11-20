import { useState, useEffect } from 'react';
import { type Issue, IssueStatus, type Status } from '../types';

export const useIssues = () => {
    const [issues, setIssues] = useState<Issue[]>([]);
    const [allStatuses, setAllStatuses] = useState<Status[]>([]);
    const [filteredStatus, setFilteredStatus] = useState<IssueStatus | 'ALL'>('ALL');
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const fetchStatuses = async () => {
            try {
                const statusesResponse = await fetch('http://localhost:8080/api/issues/statuses');
                if (!statusesResponse.ok) throw new Error(`HTTP error! status: ${statusesResponse.status}`);
                const statusesData: Status[] = await statusesResponse.json();
                setAllStatuses(statusesData);
            } catch (err) {
                setError((err as Error).message);
            }
        };

        fetchStatuses();
    }, []);

    useEffect(() => {
        const fetchIssues = async () => {
            try {
                setLoading(true);
                const url = filteredStatus === 'ALL'
                    ? 'http://localhost:8080/api/issues'
                    : `http://localhost:8080/api/issues?status=${filteredStatus}`;

                const issuesResponse = await fetch(url);
                if (!issuesResponse.ok) throw new Error(`HTTP error! status: ${issuesResponse.status}`);
                const issuesData: Issue[] = await issuesResponse.json();
                setIssues(issuesData);
            } catch (err) {
                setError((err as Error).message);
            } finally {
                setLoading(false);
            }
        };

        fetchIssues();
    }, [filteredStatus]); // Re-fetch issues when filter changes

    const addIssue = async (title: string, description: string, status: IssueStatus) => {
        try {
            const response = await fetch('http://localhost:8080/api/issues', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ title, description, status }),
            });

            if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`);

            const newIssue: Issue = await response.json();
            setIssues(prevIssues => [newIssue, ...prevIssues]);
        } catch (err) {
            setError((err as Error).message);
        }
    };

    const updateIssueStatus = async (id: string, newStatus: IssueStatus) => {
        try {
            const response = await fetch(`http://localhost:8080/api/issues/${id}/status`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ newStatus: newStatus }),
            });

            if (!response.ok) {
                const errorData = await response.json();
                throw new Error(`HTTP error! status: ${response.status} - ${errorData.message || response.statusText}`);
            }

            const updatedIssue: Issue = await response.json();
            setIssues(prevIssues =>
                prevIssues.map(issue =>
                    issue.id === id ? updatedIssue : issue
                )
            );
        } catch (err) {
            setError((err as Error).message);
        }
    };

    const handleFilterChange = (status: IssueStatus | 'ALL') => {
        setFilteredStatus(status);
    };
    
    return {
        issues, // Now `issues` directly contains the filtered list
        allStatuses,
        filteredStatus,
        setFilteredStatus: handleFilterChange,
        addIssue,
        updateIssueStatus,
        loading,
        error,
    };
};