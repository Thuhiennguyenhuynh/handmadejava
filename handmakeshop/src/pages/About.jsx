// src/pages/About.jsx
import React from "react";
import { Row, Col, Typography, Card, Image, Divider } from "antd";

const { Title, Paragraph } = Typography;
import imgabout from "../assets/images/imgabout.jpg";

export default function About() {
  return (
    <div style={{ maxWidth: 1200, margin: "50px auto", padding: "0 20px" }}>
      {/* Header */}
      <div style={{ textAlign: "center", marginBottom: 40 }}>
        <Title level={2}>Về Handmade</Title>
        <Paragraph style={{ fontSize: 16, color: "#555" }}>
          Chúng tôi tạo ra những sản phẩm thủ công tinh xảo, độc đáo và chất lượng cao, mang đến trải nghiệm đặc biệt cho từng khách hàng.
        </Paragraph>
      </div>

      {/* Section 1: About Us */}
      <Row gutter={[32, 32]} align="middle">
        <Col xs={24} md={12}>
          <Image
            src={imgabout}
            alt="about"
            style={{ borderRadius: 10 }}
          />
        </Col>
        <Col xs={24} md={12}>
          <Title level={3}>Chúng tôi là ai?</Title>
          <Paragraph>
            Handmade là nơi kết hợp giữa sáng tạo và tình yêu với nghệ thuật thủ công. Mỗi sản phẩm được làm bằng tay với sự tỉ mỉ và tâm huyết, đảm bảo chất lượng và tính độc đáo.
          </Paragraph>
          <Paragraph>
            Chúng tôi tin rằng sản phẩm thủ công không chỉ là vật dụng, mà còn là câu chuyện, là kỷ niệm và là niềm vui của người sở hữu.
          </Paragraph>
        </Col>
      </Row>

      <Divider style={{ margin: "40px 0" }} />

      {/* Section 2: Our Values */}
      <Title level={3} style={{ textAlign: "center", marginBottom: 30 }}>Giá trị của chúng tôi</Title>
      <Row gutter={[24, 24]}>
        {[
          { title: "Chất lượng cao", desc: "Sản phẩm được làm tỉ mỉ, kiểm tra kỹ lưỡng trước khi giao đến tay khách hàng." },
          { title: "Độc đáo & Sáng tạo", desc: "Mỗi sản phẩm là duy nhất, mang dấu ấn sáng tạo riêng." },
          { title: "Bền vững & Thân thiện", desc: "Sử dụng vật liệu tự nhiên, thân thiện với môi trường." },
          { title: "Trải nghiệm khách hàng", desc: "Luôn lắng nghe và đồng hành cùng khách hàng trong từng sản phẩm." },
        ].map((item, index) => (
          <Col xs={24} sm={12} md={6} key={index}>
            <Card hoverable style={{ borderRadius: 10, textAlign: "center" }}>
              <Title level={4}>{item.title}</Title>
              <Paragraph style={{ color: "#555" }}>{item.desc}</Paragraph>
            </Card>
          </Col>
        ))}
      </Row>

      <Divider style={{ margin: "40px 0" }} />

      {/* Section 3: Call to Action */}
      <div style={{ textAlign: "center", marginTop: 40 }}>
        <Title level={3}>Khám phá các sản phẩm thủ công của chúng tôi!</Title>
        <Paragraph style={{ fontSize: 16, color: "#555" }}>
          Hãy tham quan cửa hàng để tìm những món đồ độc đáo, phù hợp với phong cách và sở thích của bạn.
        </Paragraph>
      </div>
    </div>
  );
}
