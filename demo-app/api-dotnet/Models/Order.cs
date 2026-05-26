using System;

namespace api_dotnet.Models
{

    public class Order
    {

        public long Id { get; set; }

        public Datetime OrderDate { get; set; }

        public OrderStatus Status { get; set; }

        public override string ToString() =>
            $"Id={Id}, OrderDate={OrderDate}, Status={Status}";

     }
}
