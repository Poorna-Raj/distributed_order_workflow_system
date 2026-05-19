import type { ReactNode } from "react";

interface Props {
  children: ReactNode;
}

function PageWrapper({ children }: Props) {
  return (
    <div className="min-h-screen bg-gray-100">
      <div className="mx-auto max-w-7xl p-6">{children}</div>
    </div>
  );
}

export default PageWrapper;
