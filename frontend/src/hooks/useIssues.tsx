import { useState, useEffect } from 'react';
import { type Issue, IssueStatus, type Status } from '../types';

export const useIssues = () => {
    const [issues, setIssues] = useState<Issue[]>([]);
    const [allStatuses, setAllStatuses] = useState<Status[]>([]);
    const [filteredStatus, setFilteredStatus] = useState<IssueStatus | 'ALL'>('ALL');
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const fetchInitialData = async () => {
            try {
                setLoading(true);
                const [issuesResponse, statusesResponse] = await Promise.all([
                    fetch('http://localhost:8080/api/issues'),
                    fetch('http://localhost:8080/api/issues/statuses')
                ]);

                if (!issuesResponse.ok) throw new Error(`HTTP error! status: ${issuesResponse.status}`);
                if (!statusesResponse.ok) throw new Error(`HTTP error! status: ${statusesResponse.status}`);

                const issuesData: Issue[] = await issuesResponse.json();
                const statusesData: Status[] = await statusesResponse.json();

                setIssues(issuesData);
                setAllStatuses(statusesData);
            } catch (err) {
                setError((err as Error).message);
            } finally {
                setLoading(false);
            }
        };

        fetchInitialData();
    }, []);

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

    const filteredIssues = filteredStatus === 'ALL'
        ? issues
        : issues.filter(issue => issue.status === filteredStatus);

    return {
        issues: filteredIssues,
        allStatuses,
        filteredStatus,
        setFilteredStatus: handleFilterChange,
        addIssue,
        updateIssueStatus,
        loading,
        error,
    };
};