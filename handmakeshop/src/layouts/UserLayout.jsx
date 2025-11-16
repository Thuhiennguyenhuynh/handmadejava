import React from "react";
import { Outlet } from "react-router-dom";
import Header from "../components/Header";
import Footer from "../components/Footer";

const UserLayout = () => {
  return (
    <>
      <Header />
      <main>
        <Outlet /> {/* nơi các trang con như Home, About... hiển thị */}
      </main>
      <Footer />
    </>
  );
};

export default UserLayout;
