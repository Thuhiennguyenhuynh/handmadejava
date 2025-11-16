import React, { useEffect, useState } from "react";
import { Table, Button, Modal, Input, Upload, message, Form, Image } from "antd";
import { UploadOutlined, PlusOutlined } from "@ant-design/icons";
import axios from "axios";

const BannerManage = () => {
  const [banners, setBanners] = useState([]);
  const [loading, setLoading] = useState(false);
  const [open, setOpen] = useState(false);
  const [editingBanner, setEditingBanner] = useState(null);
  const [form] = Form.useForm();

  const adminToken = localStorage.getItem("adminToken");

  useEffect(() => {
    fetchBanners();
  }, []);

  const fetchBanners = async () => {
    setLoading(true);
    try {
      const res = await axios.get("http://localhost:8081/api/banners", {
        headers: { Authorization: `Bearer ${adminToken}` },
      });
      setBanners(res.data);
    } catch (err) {
      console.error("Lỗi tải banner:", err);
      message.error("Không thể tải danh sách banner");
    } finally {
      setLoading(false);
    }
  };

  const handleOpenModal = (banner = null) => {
    setEditingBanner(banner);
    if (banner) {
      form.setFieldsValue({
        title: banner.title,
        link: banner.link,
        imageUrl: banner.imageUrl,
      });
    } else {
      form.resetFields();
    }
    setOpen(true);
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Xác nhận xóa banner này?")) return;
    try {
      await axios.delete(`http://localhost:8081/api/banners/${id}`, {
        headers: { Authorization: `Bearer ${adminToken}` },
      });
      message.success("Đã xóa banner!");
      fetchBanners();
    } catch (err) {
      message.error("Không thể xóa banner");
    }
  };

 const handleSave = async (values) => {
  const formData = new FormData();
  const bannerData = {
    title: values.title,
    link: values.link,
  };

  formData.append(
    "data",
    new Blob([JSON.stringify(bannerData)], { type: "application/json" })
  );

  // ✅ Cách AntD Upload lưu file: values.image.fileList[0].originFileObj
  if (values.image && values.image.fileList && values.image.fileList.length > 0) {
    formData.append("image", values.image.fileList[0].originFileObj);
  }

  try {
    if (editingBanner) {
      await axios.put(
        `http://localhost:8081/api/banners/${editingBanner.id}`,
        formData,
        {
          headers: {
            Authorization: `Bearer ${adminToken}`,
          },
        }
      );
      message.success("Cập nhật banner thành công!");
    } else {
      await axios.post(`http://localhost:8081/api/banners`, formData, {
        headers: {
          Authorization: `Bearer ${adminToken}`,
        },
      });
      message.success("Thêm banner mới thành công!");
    }
    setOpen(false);
    fetchBanners();
  } catch (err) {
    console.error(err);
    message.error("Lưu banner thất bại!");
  }
};


  const columns = [
    {
      title: "Hình ảnh",
      dataIndex: "imageUrl",
      render: (url) => <Image width={100} src={url} alt="Banner" />,
    },
    {
      title: "Tiêu đề",
      dataIndex: "title",
    },
    {
      title: "Link",
      dataIndex: "link",
    },
    {
      title: "Thao tác",
      render: (_, record) => (
        <>
          <Button type="primary" onClick={() => handleOpenModal(record)}>
            Sửa
          </Button>{" "}
          <Button danger onClick={() => handleDelete(record.id)}>
            Xóa
          </Button>
        </>
      ),
    },
  ];

  return (
    <div style={{ padding: 20 }}>
      <h2>🎨 Quản lý Banner</h2>
      <Button
        type="primary"
        icon={<PlusOutlined />}
        style={{ marginBottom: 15 }}
        onClick={() => handleOpenModal()}
      >
        Thêm banner mới
      </Button>
      <Table
        columns={columns}
        dataSource={banners}
        rowKey="id"
        bordered
        loading={loading}
        pagination={{ pageSize: 5 }}
      />

      <Modal
        title={editingBanner ? "Cập nhật Banner" : "Thêm Banner mới"}
        open={open}
        onCancel={() => setOpen(false)}
        onOk={() => form.submit()}
        okText="Lưu"
        cancelText="Hủy"
        width={500}
      >
        <Form
          layout="vertical"
          form={form}
          onFinish={handleSave}
          initialValues={{ title: "", link: "" }}
        >
          <Form.Item
            name="title"
            label="Tiêu đề"
            rules={[{ required: true, message: "Vui lòng nhập tiêu đề banner" }]}
          >
            <Input placeholder="Nhập tiêu đề banner" />
          </Form.Item>

          <Form.Item name="link" label="Liên kết">
            <Input placeholder="Nhập URL (nếu có)" />
          </Form.Item>

          <Form.Item name="image" label="Hình ảnh">
            <Upload
              beforeUpload={() => false}
              listType="picture"
              maxCount={1}
              accept="image/*"
            >
              <Button icon={<UploadOutlined />}>Chọn ảnh</Button>
            </Upload>
            {editingBanner?.imageUrl && (
              <Image
                src={editingBanner.imageUrl}
                alt="current banner"
                width={150}
                style={{ marginTop: 10 }}
              />
            )}
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
};

export default BannerManage;
