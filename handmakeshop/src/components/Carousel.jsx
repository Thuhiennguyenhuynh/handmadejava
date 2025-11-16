import React, { useEffect, useState } from "react";
import { Carousel, Image } from "antd";
import { getAllBanners } from "../services/ApiServices";

const Banner = () => {
  const [banners, setBanners] = useState([]);

  useEffect(() => {
    const fetchBanners = async () => {
      try {
        const data = await getAllBanners();
        setBanners(data);
      } catch (error) {
        console.error("Lỗi tải banner:", error);
      }
    };
    fetchBanners();
  }, []);

  return (
    <div style={{ marginBottom: 30 }}>
      {banners.length > 0 ? (
        <Carousel autoplay>
          {banners.map((banner) => (
            <div key={banner.id} style={{ textAlign: "center" }}>
              <Image
                src={banner.imageUrl}
                alt={banner.title}
                preview={false}
                width="100%"
                height={400}
                style={{ objectFit: "cover", borderRadius: "8px" }}
              />
            </div>
          ))}
        </Carousel>
      ) : (
        <p style={{ textAlign: "center", padding: "20px" }}>Không có banner nào</p>
      )}
    </div>
  );
};

export default Banner;
