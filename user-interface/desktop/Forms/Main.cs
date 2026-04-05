using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace ParkSentryDesktop2.Forms
{
    public partial class Main : Form
    {
        private readonly Login loginForm;
        public Main(Login login)
        {
            loginForm = login;
            InitializeComponent();
        }

        protected override void OnClosed(EventArgs e)
        {
            loginForm.Show();
        }

        private void onTicketClicked(object sender, EventArgs e)
        {
            var rt = new ReviewTicket(this);
            Hide();
            rt.Show();
        }
    }
}
