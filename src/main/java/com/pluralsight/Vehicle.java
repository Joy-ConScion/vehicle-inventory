package com.pluralsight;

public class Vehicle {

    public Vehicle(long vehicleId, String makeModel, String color, int odometerReading, float price) {
    }
        public class vehicle {

            long vehicleId = 0;
            String makeModel = "";
            String color = "";
            int odometerReading = 0;
            float price = 0;

            public vehicle() {
            }

            //1
            public long getVehicleId() {
                return vehicleId;
            }

            public void setVehicleId(long vehicleId) {
                this.vehicleId = vehicleId;
            }

            //2
            public String getmakeModel() {
                return makeModel;
            }

            public void setMakeModel(String makeModel) {
                this.makeModel = makeModel;
            }

            //3
            public String getcolor() {
                return color;
            }

            public void setColor(String color) {
                this.color = color;
            }

            //4
            public int getodometerReading() {
                return odometerReading;
            }

            public void setodometerReading(int odometerReading) {
                this.odometerReading = odometerReading;
            }

            //5
            public float getprice() {
                return price;
            }

            public void setprice(float price) {
                this.price = price;
            }




        }


    }
