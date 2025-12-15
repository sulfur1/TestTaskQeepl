db = db.getSiblingDB("qeepl");

db.createCollection("users");
db.createCollection("booking_registrations");
db.createCollection("booking_payments");

db.users.insertMany([
  {
    username: "testUserOne",
    password: "1234",
    role: "USER"
  },
  {
      username: "testUserTwo",
      password: "1234",
      role: "USER"
  },
  {
    username: "testAdmin",
    password: "testAdmin",
    role: "ADMIN"
  }
]);

const bookingID_1 = db.booking_registrations.insertOne({
  userName: "testUserOne",
  token: "c3bece5e-7031-4c4b-bfaa-9b1efba5fedc",
  status: "NEW",
}).insertedId;

const bookingID_2 = db.booking_registrations.insertOne({
  userName: "testUserOne",
  token: "99ae0aed-47f9-4ade-beb5-1ede3c87a8df",
  status: "PAID",
}).insertedId;

const bookingID_3 = db.booking_registrations.insertOne({
  userName: "testUserOne",
  token: "e63773f8-15d6-4dc2-946f-cd3e2ad9fb04",
  status: "NEW",
}).insertedId;

const bookingID_4 = db.booking_registrations.insertOne({
  userName: "testUserTwo",
  token: "6f8d49ec-c275-4187-8bf7-70a3ccdf87bd",
  status: "NEW",
}).insertedId;

const bookingID_5 = db.booking_registrations.insertOne({
  userName: "testUserTwo",
  token: "b02281af-92d1-493b-a2ef-258516a8512a",
  status: "PAID",
}).insertedId;

db.booking_payments.insertMany([
  {
    bookingId: bookingID_1,
    provider: "FOREIGN_PAYMENT_PROVIDER",
    cvv: "123",
    status: "FAILED",
  },
  {
    bookingId: bookingID_2,
    provider: "RUS_PAYMENT_PROVIDER",
    cvv: "123",
    status: "SUCCESS",
  },
  {
    bookingId: bookingID_3,
    provider: "RUS_PAYMENT_PROVIDER",
    cvv: "123",
    status: "PENDING",
  },
  {
    bookingId: bookingID_4,
    provider: "RUS_PAYMENT_PROVIDER",
    cvv: "455",
    status: "SUCCESS",
  },
  {
    bookingId: bookingID_5,
    provider: "FOREIGN_PAYMENT_PROVIDER",
    cvv: "455",
    status: "PENDING",
  }
]);