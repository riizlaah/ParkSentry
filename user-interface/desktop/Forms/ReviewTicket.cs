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
    public partial class ReviewTicket : Form
    {
        private readonly Main mainWindow;
        public ReviewTicket(Main main)
        {
            mainWindow = main;
            InitializeComponent();
        }

        protected override void OnClosed(EventArgs e)
        {
            mainWindow.Show();
        }
    }
}
